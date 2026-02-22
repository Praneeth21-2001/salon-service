import React from 'react'

const CategoryCard = ({ handleCategoryClick, selectedCategory, item }) => {
  return (
    <div
      onClick={handleCategoryClick}
      className={`px-4 py-3 cursor-pointer flex gap-3 items-center rounded-lg transition-all hover:shadow-md ${
        selectedCategory === item.id 
          ? "bg-green-600 text-white shadow-lg" 
          : "bg-white hover:bg-gray-50"
      }`}
    >
      <img
        className='w-12 h-12 object-cover rounded-full ring-2 ring-offset-1 ring-transparent group-hover:ring-green-200'
        src={item.image}
        alt={item.name}
        loading="lazy"
      />
      <div>
        <h3 className='font-semibold text-sm'>{item.name}</h3>
        <p className='text-xs opacity-70'>({item.id})</p>
      </div>
    </div>
  )
}

export default CategoryCard
